import { Component, OnInit } from '@angular/core';
import { Observable, Subscription, interval } from 'rxjs';
import { map } from 'rxjs/operators';
import { NgRedux, select } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';

@Component({
  selector: 'corr-timer',
  templateUrl: './timer.component.html',
  styles: [
    '.blink_me { animation: blinker 1s linear infinite; color: red; }  @keyframes blinker {   50% { opacity: 0; } }'
  ]
})
export class TimerComponent implements OnInit {
  @select(['common', 'timerFutureDate']) future$;

  private future: Date;
  private futureString: string;
  private diff: number;
  private $counter: Observable<number>;
  private subscription: Subscription;
  private message: string;

  constructor(public store: NgRedux<any>, public commonActions: CommonActions) {
    // this.futureString = this.add_minutes(new Date(), 20).toString();

    this.future$.subscribe(data => {
      this.future = data;
    });
  }

  // add_minutes =  (dt, minutes) => {
  //   return new Date(dt.getTime() + minutes * 60000);
  // }

  dhms(t) {
    let days, hours, minutes, seconds;
    days = Math.floor(t / 86400);
    t -= days * 86400;
    hours = Math.floor(t / 3600) % 24;
    t -= hours * 3600;
    minutes = Math.floor(t / 60) % 60;
    t -= minutes * 60;
    seconds = t % 60;

    return [
      // days + 'd',
      // hours + 'h',
      minutes + 'm',
      seconds + 's'
    ].join(' ');
  }

  ngOnInit() {
    // this.future = this.add_minutes(new Date(), 20);
    this.$counter = interval(1000).pipe(
      map(x => {
        this.diff = Math.floor(
          (this.future.getTime() - new Date().getTime()) / 1000
        );

        if (this.diff < 180) {
          document.getElementById('timerSpan').className = 'blink_me';
        } else {
          if (document.getElementById('timerSpan'))
            document.getElementById('timerSpan').className = '';
        }

        return x;
      })
    );

    this.subscription = this.$counter.subscribe(
      x => (this.message = this.dhms(this.diff))
    );
  }
}

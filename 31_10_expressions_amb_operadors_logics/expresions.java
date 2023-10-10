la Clara és més jove que tu

Clara<tevaEdat

la Clara i el Marc són més joves que tu

clara < tevaEdat && marc < tevaEdat

la Clara és més jove que tu i tu ets més jove que el Marc

(clara < tevaEdat)&&(tevaEdat < marc)

la Clara no és més jove que el Marc

!(clara < marc)

no és cert que el Marc sigui més jove que la Clara

!(marc < clara)

Ni el Marc és més jove que la Clara ni tu ets més jove que el Marc

!(marc < clara) && !(tevaEdat < marc)

Tu ets més gran que la Clara i el Marc junts o bé la Clara i el Marc tenen la mateixa edat

(tevaEdat > (clara+marc)) || (clara == marc)

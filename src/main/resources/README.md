
# This application is an automatic trading bot based on news

## News Service
- connects to news flash services via websocket
- saves the news articles to the database
- associates news articles with a ticker 
- will spawn a ticker event if non already exists
- adds articles to existing ticket event if exists

### Article Evaluation Service
- Evaluates articles for actionability
- Assigns a score to each article
- Does this via either AI prompt OR through local algorithms

#### Algorithm
- Obtain a word cloud or weighted word list 
- evaluate the article against the word cloud, find average score of owords by weighted list
- check for relevancy to the ticker


## Ticker Event service
- Monitors and collects further articles
- Monitors price action
- Evaluates price action and article actionability 
- triggers position buy if threshold is met


## Position Event service
- Buys a position
- monitors pricing
- Exits the position if
-- price falls 3% or some other configurable percentage
-- price rises more than 5% but then falls 25% from its peak
-- position is open more than 3 hours


// TODO 

Get Word cloud against ticker

Gemini API studio connection


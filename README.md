# 学習ログ取得アプリケーションの開発

学習時間の記録を取るプラットフォームとして設計する。

取得した学習記録時間から、週合計学習時間の記録の表示と、棒グラフでの可視化を機能として持つweb アプリケーションとして実装する。

## 環境

- java : openjdk version "21.0.13.1"
- node : v24

## 起動方法

- frontend 

        cd frontend 
        npm install # もしインストールしていないなら実行
        
        # 起動コマンド
        npm run dev

- backend 

        cd backend
        ./gradlew bootRun


　　　　health check 用のapiは、/api/health として実装されている
        
        以下のコマンドで確認

        curl http://localhost:8080/api/health

## テスト実行方法
CI と同一のコマンドを記す

- backend テスト

        cd backend

        ./gradlew test --no-daemon

- frontend テスト

        cd frontend 

        npm ci
        npm run lint
        npm test
        npm run build



## ブランチ命名規則

- 小文字の英数字のみで命名する
- 単語の区切りにはハイフン(-)を使う
- カテゴリーごとにパス風に整理する(<接頭詞>/hoge 等)
- issue 番号をブランチ名に入れること(<接頭詞>/<Issue番号>-hoge 等)

また、ブランチ名には接頭詞をつけ、コミット内容のカテゴリーが分類可能な形で命名を行う

- feat/ : 新規機能の開発
- docs/ : ドキュメントの整理
- fix/ : バグ修正
- chore/ : 機能の改善・リファクタリング
- test/ : テスト関連

## PR の作成方法

1. ブランチを切る

        git checkout -b <接頭詞>/hoge

2. 変更をコミット & プッシュ

        git commit -m "<接頭詞>: 機能hogeの実装"
        git push origin <ブランチ名>

3. github 上に移動して、pull request を作成

    1. github 上のpull requests タブへ移動
    2. new pull requests ボタンから新規作成
    3. base: main / compare: 作業ブランチを指定
    4. pull requests として作成

PR 作成時の規約

- 本文に close #番号 を書いて Issue と紐づけること
- 本文の項目（関連 Issue / 変更内容 / 確認したこと）を明記すること
- main へのマージには CI の成功と佐藤(PM)の承認が必要で、承認後は作成者がマージすること

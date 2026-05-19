FROM node:22-alpine AS build

WORKDIR /app

RUN npm install -g @angular/cli@latest

COPY package*.json ./

RUN npm install --force

COPY . .

RUN ng build --configuration production

FROM nginx:alpine

RUN rm -rf /usr/share/nginx/html/*
RUN rm /etc/nginx/conf.d/default.conf

COPY nginx.conf /etc/nginx/conf.d/default.conf

COPY --from=build /app/dist/stickers-prove-frontend/browser /usr/share/nginx/html

EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]
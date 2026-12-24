/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

'use strict';

// [START analyticshub_v1_analyticshubservice_sharedresourcesubscriptions_list]

const {AnalyticsHubServiceClient} = require('@google-cloud/bigquery-analyticshub');
const {status} = require('@grpc/grpc-js');

const client = new AnalyticsHubServiceClient();

/**
 * Lists shared resource subscriptions for a data exchange in Analytics Hub.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region for the data exchange.
 * @param {string} dataExchangeId - The ID of the data exchange.
 */
async function listSharedResourceSubscriptions(projectId, locationId, dataExchangeId) {
  try {
    const resource = `projects/${projectId}/locations/${locationId}/dataExchanges/${dataExchangeId}`;

    const request = {
      resource,
    };

    const [subscriptions] = await client.listSharedResourceSubscriptions(request);

    if (!subscriptions || subscriptions.length === 0) {
      console.log('No shared resource subscriptions found.');
      return;
    }

    for (const subscription of subscriptions) {
      console.log(`Subscription: ${subscription.name}`);
      console.log(`State: ${subscription.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: ListSharedResourceSubscriptions request failed for data exchange ${dataExchangeId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END analyticshub_v1_analyticshubservice_sharedresourcesubscriptions_list]

module.exports = { listSharedResourceSubscriptions };
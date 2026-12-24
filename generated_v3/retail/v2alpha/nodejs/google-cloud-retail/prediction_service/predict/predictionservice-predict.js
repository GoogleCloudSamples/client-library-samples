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

// [START retail_v2alpha_predictionservice_predict]

const {PredictionServiceClient} = require('@google-cloud/retail');
const {status} = require('@grpc/grpc-js');

const client = new PredictionServiceClient();

/**
 * Use the predict method
 *
 * @param {string} servingConfigId - The ID of the serving configuration (for example, 'recently_viewed_default').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The location for the Retail service (must be 'global').
 * @param {string} catalogId - The catalog ID (typically 'default_catalog').
 */
async function predict(servingConfigId, projectId, locationId, catalogId) {
  try {
    const placement = `projects/${projectId}/locations/${locationId}/catalogs/${catalogId}/servingConfigs/${servingConfigId}`;
    const userEvent = {
      eventType: 'home-page-view',
      visitorId: 'example-visitor-id',
    };

    const request = {
      placement,
      userEvent,
    };

    const [response] = await client.predict(request);

    console.log(`Received ${response.results ? response.results.length : 0} prediction results.`);
    if (response.results) {
      for (const result of response.results) {
        console.log(`Product ID: ${result.id}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: Predict request failed for serving config ${servingConfigId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END retail_v2alpha_predictionservice_predict]

module.exports = { predict };
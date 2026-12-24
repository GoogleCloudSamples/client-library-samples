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

// [START capacityplanner_v1beta_usageservice_query_forecasts]

const {UsageServiceClient} = require('@google-cloud/capacityplanner');
const {status} = require('@grpc/grpc-js');

const client = new UsageServiceClient();

/**
 * Query forecasts for a given cloud resource type in a Google Cloud location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 */
async function queryForecasts(projectId, locationId) {
  try {
    const cloudResourceType = 'gce-vcpus';
    const parent = `projects/${projectId}/locations/${locationId}`;

    const request = {
      parent,
      cloudResourceType,
    };

    const [response] = await client.queryForecasts(request);
    console.log(`Forecasts retrieved successfully for ${parent}:`);
    if (Array.isArray(response)) {
      for (const forecast of response) {
        console.log(JSON.stringify(forecast));
      }
    } else {
      console.log(JSON.stringify(response));
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the request parameters are valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: QueryForecasts request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END capacityplanner_v1beta_usageservice_query_forecasts]

module.exports = { queryForecasts };
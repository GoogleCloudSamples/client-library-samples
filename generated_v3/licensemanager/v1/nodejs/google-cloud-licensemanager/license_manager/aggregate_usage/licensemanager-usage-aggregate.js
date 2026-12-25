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

// [START licensemanager_v1_licensemanager_aggregate_usage]

const {LicenseManagerClient} = require('@google-cloud/licensemanager');
const {status} = require('@grpc/grpc-js');

const client = new LicenseManagerClient();

/**
 * Use the aggregateUsage method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 * @param {string} configurationId - The ID of the License Manager configuration to aggregate usage for.
 */
async function aggregateUsage(projectId, locationId, configurationId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/configurations/${configurationId}`;
    const startTime = {
      seconds: Math.floor(new Date('2024-01-01T00:00:00Z').getTime() / 1000),
      nanos: 0,
    };
    const endTime = {
      seconds: Math.floor(new Date('2024-01-31T23:59:59Z').getTime() / 1000),
      nanos: 0,
    };

    const request = {
      name,
      startTime,
      endTime,
    };

    const [response] = await client.aggregateUsage(request);
    console.log(`Aggregated usage retrieved for configuration: ${name}`);
    console.log(response);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the configuration exists and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: AggregateUsage request failed for configuration ${configurationId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END licensemanager_v1_licensemanager_aggregate_usage]

module.exports = { aggregateUsage };
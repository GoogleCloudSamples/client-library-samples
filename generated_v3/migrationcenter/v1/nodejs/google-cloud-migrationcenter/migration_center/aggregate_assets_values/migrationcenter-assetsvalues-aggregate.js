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

// [START migrationcenter_v1_migrationcenter_aggregate_assets_values]

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Aggregates values for assets in a location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1').
 */
async function aggregateAssetsValues(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const aggregations = [
      {
        field: 'machine_details',
        count: {},
      },
    ];

    const [response] = await client.aggregateAssetsValues({
      parent,
      aggregations,
    });

    console.log(`Aggregated assets values for parent: ${parent}`);
    for (const result of response.results || []) {
      console.log(`Field: ${result.field}`);
      if (result.count) {
        console.log(`Count: ${result.count.value}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: AggregateAssetsValues request failed for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END migrationcenter_v1_migrationcenter_aggregate_assets_values]

module.exports = {aggregateAssetsValues};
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

// [START databasecenter_v1beta_databasecenter_aggregate_query_stats]

const {DatabaseCenterClient} = require('@google-cloud/databasecenter');
const {status} = require('@grpc/grpc-js');

const client = new DatabaseCenterClient();

/**
 * Use the aggregateQueryStats method
 *
 * @param {string} projectId - The Google Cloud project ID.
 */
async function aggregateQueryStats(projectId) {
  try {
    const parent = `projects/${projectId}`;

    const request = {
      parent,
    };

    const [response] = await client.aggregateQueryStats(request);
    console.log('Aggregated query stats retrieved successfully:');
    console.log(JSON.stringify(response, null, 2));
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the project exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Verify that the project parameter is formatted properly: ${err.message}`
      );
    } else {
      console.error(
        `Error: AggregateQueryStats request failed for project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END databasecenter_v1beta_databasecenter_aggregate_query_stats]

module.exports = { aggregateQueryStats };
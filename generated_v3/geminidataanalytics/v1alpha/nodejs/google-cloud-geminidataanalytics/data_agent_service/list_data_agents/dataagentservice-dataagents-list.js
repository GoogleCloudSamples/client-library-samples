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

// [START geminidataanalytics_v1alpha_dataagentservice_dataagents_list]

const {DataAgentServiceClient} = require('@google-cloud/geminidataanalytics');
const {status} = require('@grpc/grpc-js');

const client = new DataAgentServiceClient();

/**
 * Use the listDataAgents method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global').
 */
async function listDataAgents(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [dataAgents] = await client.listDataAgents({parent});

    for (const agent of dataAgents) {
      console.log(`Data agent: ${agent.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the appropriate permissions are granted to the account: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListDataAgents request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END geminidataanalytics_v1alpha_dataagentservice_dataagents_list]

module.exports = { listDataAgents };
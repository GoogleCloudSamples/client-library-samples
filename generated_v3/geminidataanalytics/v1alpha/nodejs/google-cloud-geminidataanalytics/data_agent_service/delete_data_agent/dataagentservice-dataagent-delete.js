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

// [START geminidataanalytics_v1alpha_dataagentservice_dataagent_delete]
'use strict';

const {DataAgentServiceClient} = require('@google-cloud/geminidataanalytics').v1alpha;

const client = new DataAgentServiceClient();

/**
 * Deletes a DataAgent resource.
 *
 * @param {string} projectId - The Google Cloud project ID where the DataAgent resides.
 * @param {string} locationId - The Google Cloud region of the DataAgent (for example, 'us-central1').
 * @param {string} dataAgentId - The resource ID of the existing DataAgent to delete.
 */
async function deleteDataAgent(projectId, locationId, dataAgentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataAgents/${dataAgentId}`;

    // Delete the DataAgent and wait for the long-running operation to complete
    const [operation] = await client.deleteDataAgent({name});
    await operation.promise();

    console.log(`Deleted DataAgent: ${name}`);
  } catch (err) {
    console.error(
      `error: Failed to delete DataAgent (projectId=${projectId}, locationId=${locationId}, dataAgentId=${dataAgentId}, code=${err.code || 'unknown'}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { deleteDataAgent };
// [END geminidataanalytics_v1alpha_dataagentservice_dataagent_delete]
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

// [START geminidataanalytics_v1beta_dataagentservice_dataagentsync_delete]
'use strict';

const {DataAgentServiceClient} = require('@google-cloud/geminidataanalytics').v1beta;
const {status} = require('@grpc/grpc-js');

const client = new DataAgentServiceClient();

/**
 * Deletes a DataAgent synchronously.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, global).
 * @param {string} dataAgentId - The ID of the DataAgent to delete.
 */
async function deleteDataAgentSync(projectId, locationId, dataAgentId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataAgents/${dataAgentId}`;
    const request = {
      name,
    };

    await client.deleteDataAgentSync(request);
    console.log(`Deleted DataAgent: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: DataAgent not found (projectId=${projectId}, locationId=${locationId}, dataAgentId=${dataAgentId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied deleting DataAgent (projectId=${projectId}, locationId=${locationId}, dataAgentId=${dataAgentId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete DataAgent (projectId=${projectId}, locationId=${locationId}, dataAgentId=${dataAgentId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteDataAgentSync };
// [END geminidataanalytics_v1beta_dataagentservice_dataagentsync_delete]
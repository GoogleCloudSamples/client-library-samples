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

// [START datalineage_v1_lineage_run_delete]

const {LineageClient} = require('@google-cloud/lineage');
const {status} = require('@grpc/grpc-js');

const client = new LineageClient();

/**
 * Use the deleteRun method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} processId - The ID of the parent lineage process. Can be caller-specified or server-generated.
 * @param {string} runId - The ID of the lineage run to delete. Can be caller-specified or server-generated.
 */
async function deleteRun(projectId, locationId, processId, runId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/processes/${processId}/runs/${runId}`;
    const [operation] = await client.deleteRun({name});
    await operation.promise();

    console.log(`Deleted run: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else {
      console.error(
        `Error: DeleteRun request failed for run ${runId} in process ${processId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END datalineage_v1_lineage_run_delete]

module.exports = { deleteRun };
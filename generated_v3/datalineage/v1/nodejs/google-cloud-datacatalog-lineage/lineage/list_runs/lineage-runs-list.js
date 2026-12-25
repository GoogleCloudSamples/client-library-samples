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

// [START datalineage_v1_lineage_runs_list]

const {LineageClient} = require('@google-cloud/lineage');
const {status} = require('@grpc/grpc-js');

const client = new LineageClient();

/**
 * Use the listRuns method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location or region ID.
 * @param {string} processId - The identifier of the parent Lineage Process. This can be caller-specified or server-generated at creation time, containing up to 200 characters from the set a-zA-Z0-9_-:.
 */
async function listRuns(projectId, locationId, processId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/processes/${processId}`;
    const [runs] = await client.listRuns({parent});

    console.log(`Listed ${runs.length} run(s) for process ${processId}.`);
    for (const run of runs) {
      console.log(`Run: ${run.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListRuns request failed for process ${processId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END datalineage_v1_lineage_runs_list]

module.exports = { listRuns };
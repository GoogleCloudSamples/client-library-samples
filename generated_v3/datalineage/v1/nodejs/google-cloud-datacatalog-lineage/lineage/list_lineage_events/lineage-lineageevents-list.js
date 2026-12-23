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

// [START datalineage_v1_lineage_lineageevents_list]

const {LineageClient} = require('@google-cloud/lineage');
const {status} = require('@grpc/grpc-js');

const client = new LineageClient();

/**
 * Use the listLineageEvents method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region.
 * @param {string} processId - The ID of the lineage process. Can be user-specified or server-generated.
 * @param {string} runId - The ID of the lineage run. Can be user-specified or server-generated.
 */
async function listLineageEvents(projectId, locationId, processId, runId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/processes/${processId}/runs/${runId}`;
    const [events] = await client.listLineageEvents({parent});

    for (const event of events) {
      console.log(`Lineage event: ${event.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent run exists and the identifiers are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListLineageEvents request failed for run ${runId} in process ${processId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END datalineage_v1_lineage_lineageevents_list]

module.exports = { listLineageEvents };
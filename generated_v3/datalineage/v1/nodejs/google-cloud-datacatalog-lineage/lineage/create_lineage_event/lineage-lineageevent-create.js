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

// [START datalineage_v1_lineage_lineageevent_create]

const {LineageClient} = require('@google-cloud/lineage');
const {status} = require('@grpc/grpc-js');

const client = new LineageClient();

/**
 * Use the createLineageEvent method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location.
 * @param {string} processId - The ID of the lineage process.
 * @param {string} runId - The ID of the lineage run under which the lineage event is created.
 */
async function createLineageEvent(projectId, locationId, processId, runId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/processes/${processId}/runs/${runId}`;
    const lineageEvent = {
      startTime: {
        seconds: Math.floor(Date.now() / 1000),
        nanos: 0,
      },
    };

    const [response] = await client.createLineageEvent({
      parent,
      lineageEvent,
    });

    console.log(`Created lineage event: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent run exists and the identifiers are correct: ${err.message}`
      );
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Check that the lineage event does not already exist: ${err.message}`
      );
    } else {
      console.error(
        `Error: CreateLineageEvent request failed for run ${runId} under process ${processId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END datalineage_v1_lineage_lineageevent_create]

module.exports = { createLineageEvent };
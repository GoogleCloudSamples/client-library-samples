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

// [START datalineage_v1_lineage_process_open_lineage_run_event]

const crypto = require('crypto');
const {LineageClient} = require('@google-cloud/lineage');
const {status} = require('@grpc/grpc-js');

const client = new LineageClient();

/**
 * Use the processOpenLineageRunEvent method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for Data Lineage resources (e.g., us-central1).
 */
async function processOpenLineageRunEvent(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const jobStruct = {
      fields: {
        namespace: {stringValue: 'example-namespace'},
        name: {stringValue: 'example-job'},
      },
    };

    const runStruct = {
      fields: {
        runId: {stringValue: crypto.randomUUID()},
      },
    };

    const openLineage = {
      fields: {
        eventType: {stringValue: 'START'},
        eventTime: {stringValue: new Date().toISOString()},
        producer: {stringValue: 'https://example.com/producer'},
        schemaURL: {stringValue: 'https://openlineage.io/spec/1-0-5/OpenLineage.json'},
        job: {structValue: jobStruct},
        run: {structValue: runStruct},
      },
    };

    const [response] = await client.processOpenLineageRunEvent({
      parent,
      openLineage,
    });

    console.log('Processed OpenLineage run event successfully.');
    console.log(`Process: ${response.process}`);
    console.log(`Run: ${response.run}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the resource exists and the ID is correct: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`Error: Check that the request parameters and OpenLineage event payload are valid: ${err.message}`);
    } else {
      console.error(
        `Error: ProcessOpenLineageRunEvent request failed for project ${projectId} in location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END datalineage_v1_lineage_process_open_lineage_run_event]

module.exports = { processOpenLineageRunEvent };
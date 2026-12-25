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

// [START eventarc_v1_eventarc_pipelines_list]
'use strict';

const {EventarcClient} = require('@google-cloud/eventarc');
const {status} = require('@grpc/grpc-js');

const client = new EventarcClient();

/**
 * Lists Eventarc pipelines in a specific location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location for the pipelines (for example, 'us-central1').
 */
async function listPipelines(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [pipelines] = await client.listPipelines({
      parent,
    });

    if (pipelines.length === 0) {
      console.log('No pipelines found.');
      return;
    }

    for (const pipeline of pipelines) {
      console.log(`Pipeline: ${pipeline.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied in projects/${projectId}/locations/${locationId}: ${err.message}`);
    } else {
      console.error(`error: failed to list pipelines in projects/${projectId}/locations/${locationId} (${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listPipelines };
// [END eventarc_v1_eventarc_pipelines_list]
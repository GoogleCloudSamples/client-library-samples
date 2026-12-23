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

// [START livestream_v1_livestreamservice_inputs_list]
'use strict';

const {LivestreamServiceClient} = require('@google-cloud/livestream');
const {status} = require('@grpc/grpc-js');

const client = new LivestreamServiceClient();

/**
 * Lists the Live Stream inputs for a given location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the inputs are located (for example, 'us-central1').
 */
async function listInputs(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const [inputs] = await client.listInputs({parent});

    console.log(`Inputs in ${parent}:`);
    for (const input of inputs) {
      console.log(`- ${input.name} (${input.type})`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Resource not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Live Stream API error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listInputs };
// [END livestream_v1_livestreamservice_inputs_list]
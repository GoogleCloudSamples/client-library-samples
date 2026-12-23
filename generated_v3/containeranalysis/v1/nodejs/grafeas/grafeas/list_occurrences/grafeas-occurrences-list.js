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

// [START containeranalysis_v1_grafeas_occurrences_list]
'use strict';

const {GrafeasClient} = require('@google-cloud/grafeas');
const {status} = require('@grpc/grpc-js');

const client = new GrafeasClient({
  scopes: ['https://www.googleapis.com/auth/cloud-platform'],
});

/**
 * Lists occurrences for a specified Google Cloud project.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 */
async function listOccurrences(projectId) {
  const parent = `projects/${projectId}`;
  try {
    const [occurrences] = await client.listOccurrences({parent});

    console.log(`Retrieved ${occurrences.length} occurrences for ${parent}:`);
    for (const occurrence of occurrences) {
      console.log(`- Occurrence: ${occurrence.name} (Kind: ${occurrence.kind})`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for parent ${parent} (projectId=${projectId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for parent ${parent} (projectId=${projectId}): ${err.message}`);
    } else if (err.code !== undefined && Object.values(status).includes(err.code)) {
      console.error(`error: API error (status ${err.code}) for parent ${parent} (projectId=${projectId}): ${err.message}`);
    } else {
      console.error(`error: Failed to list occurrences for parent ${parent} (projectId=${projectId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listOccurrences };
// [END containeranalysis_v1_grafeas_occurrences_list]
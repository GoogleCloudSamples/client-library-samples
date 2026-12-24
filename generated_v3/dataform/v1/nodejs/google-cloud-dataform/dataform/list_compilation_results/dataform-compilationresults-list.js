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

// [START dataform_v1_dataform_compilationresults_list]
'use strict';

const {DataformClient} = require('@google-cloud/dataform').v1;
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Lists compilation results for a Dataform repository.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1').
 * @param {string} repositoryId - The caller-assigned identifier of the Dataform repository (for example, 'example-repository-id').
 */
async function listCompilationResults(projectId, locationId, repositoryId) {
  const parent = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}`;

  try {
    const [compilationResults] = await client.listCompilationResults({
      parent,
    });

    console.log(`Found ${compilationResults.length} compilation result(s):`);
    for (const compilationResult of compilationResults) {
      console.log(`- ${compilationResult.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Repository not found at ${parent}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing ${parent}`);
    } else {
      console.error(`error: Failed to list compilation results for ${parent}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listCompilationResults };
// [END dataform_v1_dataform_compilationresults_list]
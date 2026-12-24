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

// [START dataform_v1beta1_dataform_compilationresult_get]
'use strict';

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Retrieves a compilation result from a Dataform repository.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Dataform repository.
 * @param {string} locationId - The region where the repository is located (for example, 'us-central1').
 * @param {string} repositoryId - The ID of an existing Dataform repository.
 * @param {string} compilationResultId - The server-generated ID of the compilation result.
 */
async function getCompilationResult(projectId, locationId, repositoryId, compilationResultId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/compilationResults/${compilationResultId}`;

    const [response] = await client.getCompilationResult({
      name,
    });

    console.log(`Compilation result name: ${response.name}`);
    console.log(`Git commitish: ${response.gitCommitish || 'none'}`);
    console.log(`Dataform core version: ${response.dataformCoreVersion || 'unspecified'}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Compilation result not found (project=${projectId}, location=${locationId}, repository=${repositoryId}, compilationResult=${compilationResultId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, repository=${repositoryId}, compilationResult=${compilationResultId}): ${err.message}`);
    } else {
      console.error(`error: Failed to retrieve compilation result (project=${projectId}, location=${locationId}, repository=${repositoryId}, compilationResult=${compilationResultId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getCompilationResult };
// [END dataform_v1beta1_dataform_compilationresult_get]
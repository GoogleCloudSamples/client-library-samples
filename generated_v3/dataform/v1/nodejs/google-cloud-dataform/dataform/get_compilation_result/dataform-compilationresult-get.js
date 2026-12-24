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

// [START dataform_v1_dataform_compilationresult_get]

const {DataformClient} = require('@google-cloud/dataform');
const {status} = require('@grpc/grpc-js');

const client = new DataformClient();

/**
 * Use the getCompilationResult method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID, such as us-central1.
 * @param {string} repositoryId - The caller-specified ID of the Dataform repository.
 * @param {string} compilationResultId - The server-generated ID of the Dataform compilation result, captured from a previous create or list operation.
 */
async function getCompilationResult(projectId, locationId, repositoryId, compilationResultId) {
  try {
    const name = client.compilationResultPath(
      projectId,
      locationId,
      repositoryId,
      compilationResultId
    );

    const [compilationResult] = await client.getCompilationResult({name});

    console.log(`Compilation result name: ${compilationResult.name}`);
    if (compilationResult.codeCompilationConfig) {
      console.log(
        `Default database: ${compilationResult.codeCompilationConfig.defaultDatabase}`
      );
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetCompilationResult request failed for compilation result ${compilationResultId} in repository ${repositoryId}, location ${locationId}, project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataform_v1_dataform_compilationresult_get]

module.exports = { getCompilationResult };
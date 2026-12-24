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

// [START cloudbuild_v1_cloudbuild_retry_build]

const {CloudBuildClient} = require('@google-cloud/cloudbuild');
const {status} = require('@grpc/grpc-js');

const client = new CloudBuildClient();

/**
 * Retries an existing Cloud Build.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} buildId - The server-generated unique identifier of the build to retry. Read this from an existing build.
 */
async function retryBuild(projectId, buildId) {
  try {
    const request = {
      projectId,
      id: buildId,
    };

    // Initiates the retry build operation and waits for it to complete.
    const [operation] = await client.retryBuild(request);
    const [response] = await operation.promise();

    console.log(`Build retried successfully: ${response.id}`);
    console.log(`Build status: ${response.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: RetryBuild failed for build ${buildId} in project ${projectId}: ${err.message}`
    );
  }
}

// [END cloudbuild_v1_cloudbuild_retry_build]

module.exports = { retryBuild };
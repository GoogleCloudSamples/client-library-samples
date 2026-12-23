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

// [START cloudbuild_v1_cloudbuild_run_build_trigger]
'use strict';

const {CloudBuildClient} = require('@google-cloud/cloudbuild');
const {status} = require('@grpc/grpc-js');

const client = new CloudBuildClient();

/**
 * Use the runBuildTrigger method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} triggerId - ID of the Trigger (for example, 'example-trigger-id')
 */
async function runBuildTrigger(projectId, triggerId) {
  try {
    const source = {
      projectId,
      repoName: 'example-repo',
      branchName: 'main',
    };

    const request = {
      projectId,
      triggerId,
      source,
    };

    // RunBuildTrigger returns a long-running operation
    const [operation] = await client.runBuildTrigger(request);
    const [build] = await operation.promise();

    console.log(`Build triggered successfully. Build ID: ${build.id}`);
    console.log(`Build status: ${build.status}`);
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.PERMISSION_DENIED ||
      err.code === status.FAILED_PRECONDITION
    ) {
      console.error(
        `error: Failed to run build trigger ${triggerId} in project ${projectId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { runBuildTrigger };
// [END cloudbuild_v1_cloudbuild_run_build_trigger]
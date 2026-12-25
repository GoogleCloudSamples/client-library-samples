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

// [START cloudbuild_v1_cloudbuild_approve_build]
'use strict';

const {CloudBuildClient} = require('@google-cloud/cloudbuild');
const {status} = require('@grpc/grpc-js');

const client = new CloudBuildClient();

/**
 * Use the approveBuild method
 *
 * @param {string} projectId - ID of the Google Cloud project hosting the build.
 * @param {string} buildId - The server-generated unique identifier of the pending build. Read it from an existing Build resource that requires approval.
 */
async function approveBuild(projectId, buildId) {
  try {
    const name = `projects/${projectId}/builds/${buildId}`;
    const approvalResult = {
      decision: 'APPROVED',
      comment: 'Build approved for deployment.',
    };

    const request = {
      name,
      approvalResult,
    };

    const [operation] = await client.approveBuild(request);
    const [build] = await operation.promise();

    console.log(`Build approval complete. Build ID: ${build.id}`);
    console.log(`Current build status: ${build.status}`);
    return build;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Build resource not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Build is not in a pending approval state: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied while approving build: ${err.message}`);
    } else {
      console.error(`Failed to approve build: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { approveBuild };
// [END cloudbuild_v1_cloudbuild_approve_build]
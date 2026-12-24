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

// [START cloudbuild_v1_cloudbuild_buildtrigger_delete]
'use strict';

const {CloudBuildClient} = require('@google-cloud/cloudbuild');
const {status} = require('@grpc/grpc-js');

const client = new CloudBuildClient();

/**
 * Deletes an existing Cloud Build trigger in a Google Cloud project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} triggerId - The unique identifier or user-assigned name of the BuildTrigger.
 */
async function deleteBuildTrigger(projectId, triggerId) {
  try {
    const request = {
      projectId,
      triggerId,
    };

    await client.deleteBuildTrigger(request);
    console.log(`Deleted build trigger: ${triggerId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Build trigger not found (projectId=${projectId}, triggerId=${triggerId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for build trigger (projectId=${projectId}, triggerId=${triggerId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete build trigger (projectId=${projectId}, triggerId=${triggerId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteBuildTrigger };
// [END cloudbuild_v1_cloudbuild_buildtrigger_delete]
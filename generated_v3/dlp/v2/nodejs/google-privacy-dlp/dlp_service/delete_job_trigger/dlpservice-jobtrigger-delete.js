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

// [START dlp_v2_dlpservice_jobtrigger_delete]
'use strict';

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Use the deleteJobTrigger method
 *
 * @param {string} projectId - The Google Cloud project ID that owns the job trigger.
 * @param {string} jobTriggerId - The unique identifier of the JobTrigger to delete. Sourced from an existing JobTrigger resource.
 */
async function deleteJobTrigger(projectId, jobTriggerId) {
  try {
    const name = `projects/${projectId}/jobTriggers/${jobTriggerId}`;

    const request = {
      name,
    };

    await client.deleteJobTrigger(request);
    console.log(`Successfully deleted job trigger: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Job trigger not found (projectId=${projectId}, jobTriggerId=${jobTriggerId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied to delete job trigger (projectId=${projectId}, jobTriggerId=${jobTriggerId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete job trigger (projectId=${projectId}, jobTriggerId=${jobTriggerId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteJobTrigger };
// [END dlp_v2_dlpservice_jobtrigger_delete]
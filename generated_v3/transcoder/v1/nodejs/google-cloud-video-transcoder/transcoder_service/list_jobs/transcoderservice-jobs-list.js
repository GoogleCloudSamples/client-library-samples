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

// [START transcoder_v1_transcoderservice_jobs_list]
'use strict';

const {TranscoderServiceClient} = require('@google-cloud/video-transcoder');
const {status} = require('@grpc/grpc-js');

const client = new TranscoderServiceClient();

/**
 * Use the listJobs method
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 */
async function listJobs(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [jobs] = await client.listJobs(request);

    console.log('Transcoding jobs:');
    for (const job of jobs) {
      console.log(`- Job name: ${job.name}`);
      console.log(`  State: ${job.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Parent resource not found (projectId=${projectId}, locationId=${locationId}): ${err.message || err}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while retrieving transcoding jobs (projectId=${projectId}, locationId=${locationId}): ${err.message || err}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided to TranscoderService (projectId=${projectId}, locationId=${locationId}): ${err.message || err}`);
    } else {
      console.error(`error: Failed to list transcoding jobs (projectId=${projectId}, locationId=${locationId}): ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { listJobs };
// [END transcoder_v1_transcoderservice_jobs_list]
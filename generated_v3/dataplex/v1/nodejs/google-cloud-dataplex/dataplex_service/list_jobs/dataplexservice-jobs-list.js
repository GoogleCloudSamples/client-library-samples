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

// [START dataplex_v1_dataplexservice_jobs_list]
'use strict';

const {DataplexServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataplexServiceClient();

/**
 * Lists jobs for a Dataplex task.
 *
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} lakeId - ID of the Lake (for example, 'example-lake-id')
 * @param {string} taskId - ID of the Task (for example, 'example-task-id')
 * @param {string} projectId - The Google Cloud project ID.
 */
async function listJobs(locationId, lakeId, taskId, projectId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/lakes/${lakeId}/tasks/${taskId}`;
    const [jobs] = await client.listJobs({parent});

    for (const job of jobs) {
      console.log(`Job Name: ${job.name}`);
      console.log(`Job State: ${job.state}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: resource not found for project=${projectId} location=${locationId} lake=${lakeId} task=${taskId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: permission denied for project=${projectId} location=${locationId} lake=${lakeId} task=${taskId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument for project=${projectId} location=${locationId} lake=${lakeId} task=${taskId}: ${err.message}`);
    } else {
      console.error(`error: listJobs failed for project=${projectId} location=${locationId} lake=${lakeId} task=${taskId}: ${err.message || err}`);
    }
    throw err;
  }
}

module.exports = { listJobs };
// [END dataplex_v1_dataplexservice_jobs_list]
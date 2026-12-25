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

// [START dlp_v2_dlpservice_hybrid_inspect_job_trigger]

const {DlpServiceClient} = require('@google-cloud/dlp');
const {status} = require('@grpc/grpc-js');

const client = new DlpServiceClient();

/**
 * Triggers hybrid inspection on a job trigger.
 *
 * @param {string} projectId - The Google Cloud project ID where the hybrid job trigger is located.
 * @param {string} locationId - The Google Cloud region or location of the job trigger (for example, 'global' or 'us-central1').
 * @param {string} jobTriggerId - The identifier of the hybrid job trigger to execute.
 */
async function hybridInspectJobTrigger(projectId, locationId, jobTriggerId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/jobTriggers/${jobTriggerId}`;

    const containerDetails = {
      fullPath: 'storage/example-bucket/example-file.txt',
    };
    const findingDetails = {
      containerDetails,
    };
    const item = {
      value: 'Contact representative at support@example.com or 555-0199.',
    };
    const hybridItem = {
      item,
      findingDetails,
    };

    const request = {
      name,
      hybridItem,
    };

    const [response] = await client.hybridInspectJobTrigger(request);
    console.log('Hybrid inspect job trigger invoked successfully.');
    return response;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: hybridInspectJobTrigger request failed for job trigger ${jobTriggerId} in project ${projectId} at location ${locationId}: ${err.message}`
    );
  }
}

// [END dlp_v2_dlpservice_hybrid_inspect_job_trigger]

module.exports = { hybridInspectJobTrigger };
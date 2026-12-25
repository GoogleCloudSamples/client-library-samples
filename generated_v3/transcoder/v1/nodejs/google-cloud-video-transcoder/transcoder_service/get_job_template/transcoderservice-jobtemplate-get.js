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

// [START transcoder_v1_transcoderservice_jobtemplate_get]
'use strict';

const {TranscoderServiceClient} = require('@google-cloud/video-transcoder');
const {status} = require('@grpc/grpc-js');

const client = new TranscoderServiceClient();

/**
 * Retrieves a Transcoder job template.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id')
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'us-central1')
 * @param {string} jobTemplateId - The ID of the job template to retrieve (for example, 'example-job-template').
 */
async function getJobTemplate(projectId, locationId, jobTemplateId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/jobTemplates/${jobTemplateId}`;
    const request = {
      name,
    };

    const [response] = await client.getJobTemplate(request);
    console.log(`Job template: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Job template not found (projectId=${projectId}, locationId=${locationId}, jobTemplateId=${jobTemplateId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (projectId=${projectId}, locationId=${locationId}, jobTemplateId=${jobTemplateId}): ${err.message}`);
    } else {
      console.error(`error: API error retrieving job template (projectId=${projectId}, locationId=${locationId}, jobTemplateId=${jobTemplateId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getJobTemplate };
// [END transcoder_v1_transcoderservice_jobtemplate_get]
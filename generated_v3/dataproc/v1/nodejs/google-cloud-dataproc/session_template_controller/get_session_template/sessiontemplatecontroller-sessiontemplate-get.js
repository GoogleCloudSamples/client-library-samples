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

// [START dataproc_v1_sessiontemplatecontroller_sessiontemplate_get]

const {SessionTemplateControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Retrieves a Dataproc session template.
 *
 * @param {string} projectId - The Google Cloud project ID where the session template is located.
 * @param {string} locationId - The Dataproc region where the session template resides.
 * @param {string} sessionTemplateId - The ID of the session template to retrieve.
 */
async function getSessionTemplate(projectId, locationId, sessionTemplateId) {
  try {
    const client = new SessionTemplateControllerClient({
      apiEndpoint: `${locationId}-dataproc.googleapis.com`,
    });

    const name = `projects/${projectId}/locations/${locationId}/sessionTemplates/${sessionTemplateId}`;
    const [sessionTemplate] = await client.getSessionTemplate({name});

    console.log(`Retrieved session template: ${sessionTemplate.name}`);
    return sessionTemplate;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetSessionTemplate request failed for session template ${sessionTemplateId} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataproc_v1_sessiontemplatecontroller_sessiontemplate_get]

module.exports = {getSessionTemplate};
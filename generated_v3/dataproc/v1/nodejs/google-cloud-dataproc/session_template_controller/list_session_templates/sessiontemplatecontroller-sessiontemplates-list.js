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

// [START dataproc_v1_sessiontemplatecontroller_sessiontemplates_list]

const {SessionTemplateControllerClient} = require('@google-cloud/dataproc');
const {status} = require('@grpc/grpc-js');

/**
 * Lists Dataproc session templates in a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Dataproc region.
 */
async function listSessionTemplates(projectId, locationId) {
  try {
    const client = new SessionTemplateControllerClient({
      apiEndpoint:
        locationId === 'global'
          ? 'dataproc.googleapis.com'
          : `${locationId}-dataproc.googleapis.com`,
    });

    const parent = `projects/${projectId}/locations/${locationId}`;

    const [templates] = await client.listSessionTemplates({parent});

    if (templates.length === 0) {
      console.log('No session templates found.');
    } else {
      for (const template of templates) {
        console.log(`Session template: ${template.name}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the parent resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that credentials have sufficient permissions: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListSessionTemplates failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END dataproc_v1_sessiontemplatecontroller_sessiontemplates_list]

module.exports = {listSessionTemplates};
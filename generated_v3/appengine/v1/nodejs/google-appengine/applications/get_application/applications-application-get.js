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

// [START appengine_v1_applications_application_get]

const {ApplicationsClient} = require('@google-cloud/appengine-admin');
const {status} = require('@grpc/grpc-js');

const client = new ApplicationsClient();

/**
 * Use the getApplication method
 *
 * @param {string} projectId - The Google Cloud project ID containing the App Engine application.
 */
async function getApplication(projectId) {
  const name = `apps/${projectId}`;

  try {
    const [application] = await client.getApplication({name});

    console.log(`Application ID: ${application.id}`);
    console.log(`Location: ${application.locationId}`);
    console.log(`Default hostname: ${application.defaultHostname}`);
    console.log(`Serving status: ${application.servingStatus}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the project ID is correct: ${err.message}`
      );
      return;
    }
    if (err.code === status.PERMISSION_DENIED) {
      console.error(
        `Error: Check that the credentials have required permissions: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: getApplication request failed for application ${name} in project ${projectId}: ${err.message}`
    );
  }
}

// [END appengine_v1_applications_application_get]

module.exports = { getApplication };
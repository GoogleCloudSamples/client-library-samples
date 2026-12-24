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

// [START appengine_v1_applications_application_update]

const {ApplicationsClient} = require('@google-cloud/appengine-admin');
const {status} = require('@grpc/grpc-js');

const client = new ApplicationsClient();

/**
 * Updates an App Engine application configuration.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the App Engine application.
 */
async function updateApplication(projectId) {
  try {
    const name = `apps/${projectId}`;
    const application = {
      authDomain: 'gmail.com',
    };
    const updateMask = {
      paths: ['auth_domain'],
    };

    // UpdateApplication returns a long-running operation.
    const [operation] = await client.updateApplication({
      name,
      application,
      updateMask,
    });
    const [response] = await operation.promise();

    console.log(`Updated application: ${response.name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the App Engine application exists and the project ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: UpdateApplication request failed for application apps/${projectId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END appengine_v1_applications_application_update]

module.exports = { updateApplication };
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

// [START apphub_v1_apphub_applications_list]
'use strict';

const {AppHubClient} = require('@google-cloud/apphub');

const client = new AppHubClient();

/**
 * Lists applications registered in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud location where applications are located (for example, 'us-central1' or 'global').
 */
async function listApplications(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [applications] = await client.listApplications(request);

    if (!applications || applications.length === 0) {
      console.log('No applications found.');
      return;
    }

    for (const application of applications) {
      const createTime = application.createTime
        ? new Date(Number(application.createTime.seconds) * 1000).toISOString()
        : 'N/A';
      const scopeType = application.scope ? application.scope.type : 'N/A';
      console.log(`Application Name: ${application.name}`);
      console.log(`Create Time: ${createTime}`);
      console.log(`Display Name: ${application.displayName}`);
      console.log(`Scope Type: ${scopeType}`);
      console.log(`State: ${application.state}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list applications for project ${projectId} in location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listApplications };
// [END apphub_v1_apphub_applications_list]
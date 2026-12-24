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

// [START composer_v1beta1_environments_environment_update]
'use strict';

const {v1beta1} = require('@google-cloud/orchestration-airflow');

const client = new v1beta1.EnvironmentsClient({fallback: true});

/**
 * Updates labels on a Cloud Composer environment.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the Cloud Composer environment resides (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment to update.
 */
async function updateEnvironment(projectId, locationId, environmentId) {
  try {
    const formattedName = client.environmentPath(projectId, locationId, environmentId);

    const updateMask = {
      paths: ['labels'],
    };

    const environment = {
      name: formattedName,
      labels: {
        env: 'testing',
      },
    };

    const request = {
      name: formattedName,
      environment,
      updateMask,
    };

    // UpdateEnvironment is a long-running operation; await completion.
    const [operation] = await client.updateEnvironment(request);
    const [response] = await operation.promise();

    console.log(`Environment updated: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    console.log(`Labels: ${JSON.stringify(response.labels)}`);
    console.log(`State: ${response.state}`);
    console.log(`UUID: ${response.uuid}`);
  } catch (err) {
    console.error(
      `error: failed to update environment ${environmentId} in project ${projectId} location ${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updateEnvironment };
// [END composer_v1beta1_environments_environment_update]
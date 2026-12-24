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

// [START composer_v1beta1_environments_check_upgrade]
'use strict';

const {EnvironmentsClient} = require('@google-cloud/orchestration-airflow').v1beta1;

const client = new EnvironmentsClient();

/**
 * Checks whether an image upgrade on a Cloud Composer environment succeeds.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the environment is located (for example, 'us-central1').
 * @param {string} environmentId - The ID of the Cloud Composer environment to check upgrade for.
 * @param {string} imageVersion - The target software image version to check upgrade compatibility against (for example, 'composer-3-airflow-2.9.3').
 */
async function checkUpgrade(projectId, locationId, environmentId, imageVersion) {
  try {
    const environment = `projects/${projectId}/locations/${locationId}/environments/${environmentId}`;
    const request = {
      environment,
      imageVersion,
    };

    const [operation] = await client.checkUpgrade(request);
    const [response] = await operation.promise();

    console.log(`Upgrade check completed for image version: ${response.imageVersion || imageVersion}`);
    console.log(`PyPI module conflict status: ${response.containsPypiModulesConflict}`);
    if (response.buildLogUri) {
      console.log(`Build log URL: ${response.buildLogUri}`);
    }
  } catch (err) {
    console.error(`error: checkUpgrade failed for project=${projectId}, location=${locationId}, environment=${environmentId}, imageVersion=${imageVersion}: ${err.message}`);
    throw err;
  }
}

module.exports = { checkUpgrade };
// [END composer_v1beta1_environments_check_upgrade]
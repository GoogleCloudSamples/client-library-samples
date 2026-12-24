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

// [START sqladmin_v1_sqlinstancesservice_diskshrinkconfig_get]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Retrieves the disk shrink configuration for a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the project that contains the instance.
 * @param {string} instanceId - Cloud SQL instance ID (caller-chosen). This does not include the project ID.
 */
async function getDiskShrinkConfig(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [response] = await client.getDiskShrinkConfig(request);
    console.log(`Minimal target size: ${response.minimalTargetSizeGb} GB`);
    if (response.message) {
      console.log(`Message: ${response.message}`);
    }
  } catch (err) {
    console.error(
      `error: failed to get disk shrink config for instance=${instanceId} in project=${projectId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { getDiskShrinkConfig };
// [END sqladmin_v1_sqlinstancesservice_diskshrinkconfig_get]
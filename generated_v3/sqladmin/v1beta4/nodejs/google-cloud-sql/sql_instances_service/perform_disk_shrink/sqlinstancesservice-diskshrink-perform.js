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

// [START sqladmin_v1beta4_sqlinstancesservice_perform_disk_shrink]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Performs a disk shrink operation on a Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the project that contains the instance.
 * @param {string} instanceId - Cloud SQL instance ID. This does not include the project ID.
 */
async function performDiskShrink(projectId, instanceId) {
  try {
    const body = {
      targetSizeGb: 60,
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body: body,
    };

    const [operation] = await client.performDiskShrink(request);
    console.log(`Disk shrink operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: failed to perform disk shrink for project=${projectId}, instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { performDiskShrink };
// [END sqladmin_v1beta4_sqlinstancesservice_perform_disk_shrink]
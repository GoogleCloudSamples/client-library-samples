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

// [START sqladmin_v1beta4_sqlinstancesservice_clone]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Clones an existing Cloud SQL instance.
 *
 * @param {string} projectId - Project ID of the source Cloud SQL instance.
 * @param {string} instanceId - Source Cloud SQL instance ID without the project ID.
 */
async function clone(projectId, instanceId) {
  try {
    const body = {
      cloneContext: {
        destinationInstanceName: 'example-cloned-instance',
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [operation] = await client.clone(request);
    console.log(`Clone operation started: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    console.error(
      `error: failed to clone Cloud SQL instance (projectId=${projectId}, instanceId=${instanceId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { clone };
// [END sqladmin_v1beta4_sqlinstancesservice_clone]
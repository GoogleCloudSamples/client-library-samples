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

// [START sqladmin_v1_sqlinstancesservice_clone]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Clones a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the source Cloud SQL instance.
 * @param {string} instanceId - The ID of the Cloud SQL instance to be cloned (source), excluding the project ID.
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
    console.log(`Cloning operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `error: destination instance already exists (project=${projectId}, instance=${instanceId}): ${err.message}`
      );
    } else if (err.code === status.NOT_FOUND) {
      console.error(
        `error: source instance not found (project=${projectId}, instance=${instanceId}): ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `error: precondition failed (project=${projectId}, instance=${instanceId}): ${err.message}`
      );
    } else {
      console.error(
        `error: failed to clone instance (project=${projectId}, instance=${instanceId}): ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { clone };
// [END sqladmin_v1_sqlinstancesservice_clone]
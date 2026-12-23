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

// [START sqladmin_v1_sqlinstancesservice_stop_replica]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: true});
const sqlService = client._protos.lookupService('google.cloud.sql.v1.SqlInstancesService');
sqlService.resolveAll();
for (const option of sqlService.methods.StopReplica.parsedOptions || []) {
  if (option['(google.api.http)']) {
    option['(google.api.http)'].body = '*';
  }
}

/**
 * Stops replication on a Cloud SQL read replica instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL read replica instance.
 * @param {string} instanceId - The Cloud SQL read replica instance ID (name) for which replication should be stopped. Does not include the project ID.
 */
async function stopReplica(projectId, instanceId) {
  try {
    const request = {
      project: projectId,
      instance: instanceId,
    };

    const [operation] = await client.stopReplica(request);
    console.log(`Stop replica operation initiated: ${operation.name}`);
    console.log(`Operation status: ${operation.status}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Instance ${instanceId} or project ${projectId} not found: ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`Replication cannot be stopped due to precondition failure: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied for project ${projectId}: ${err.message}`);
    } else if (err.code) {
      console.error(`Google API error [${err.code}]: ${err.message}`);
    } else {
      console.error(`Unexpected error: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { stopReplica };
// [END sqladmin_v1_sqlinstancesservice_stop_replica]
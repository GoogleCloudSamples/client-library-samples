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

// [START sqladmin_v1_sqlinstancesservice_failover]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');
const {status} = require('@grpc/grpc-js');

const client = new SqlInstancesServiceClient({fallback: 'rest'});

/**
 * Initiates a manual failover for a high-availability Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID. This does not include the project ID.
 */
async function failover(projectId, instanceId) {
  try {
    // Retrieve instance metadata to obtain the current settings version.
    const [instance] = await client.get({
      project: projectId,
      instance: instanceId,
    });

    // Cloud SQL requires the current settings version to validate failover requests.
    const settingsVersion =
      instance.settings?.settingsVersion?.value ??
      instance.settings?.settingsVersion;
    const body = {
      failoverContext: {
        settingsVersion,
      },
    };

    const [operation] = await client.failover({
      project: projectId,
      instance: instanceId,
      body,
    });

    console.log(`Failover initiated for instance ${instanceId}. Operation name: ${operation.name}`);
  } catch (err) {
    if (err.code === status.FAILED_PRECONDITION || err.code === 412) {
      console.error(`error: failover precondition failed for project=${projectId} instance=${instanceId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND || err.code === 404) {
      console.error(`error: instance not found for project=${projectId} instance=${instanceId}: ${err.message}`);
    } else {
      console.error(`error: failover failed for project=${projectId} instance=${instanceId} (code=${err.code}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { failover };
// [END sqladmin_v1_sqlinstancesservice_failover]
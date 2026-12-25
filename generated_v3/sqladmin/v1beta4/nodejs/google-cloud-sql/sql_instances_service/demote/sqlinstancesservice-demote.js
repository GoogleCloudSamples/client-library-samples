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

// [START sqladmin_v1beta4_sqlinstancesservice_demote]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: 'rest'});

/**
 * Demotes a standalone Cloud SQL instance into a read replica.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID of the standalone instance to demote.
 * @param {string} [sourceRepresentativeInstanceName] - The Cloud SQL source representation instance name.
 */
async function demote(
  projectId,
  instanceId,
  sourceRepresentativeInstanceName = 'example-external-primary-instance'
) {
  try {
    const body = {
      demoteContext: {
        sourceRepresentativeInstanceName,
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [operation] = await client.demote(request);
    console.log(`Demote operation initiated: ${operation.name}`);
  } catch (err) {
    console.error(
      `error: demote failed for project=${projectId} instance=${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { demote };
// [END sqladmin_v1beta4_sqlinstancesservice_demote]
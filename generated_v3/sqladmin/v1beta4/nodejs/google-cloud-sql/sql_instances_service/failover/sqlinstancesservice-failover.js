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

// [START sqladmin_v1beta4_sqlinstancesservice_failover]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: 'rest'});

/**
 * Initiates a manual failover of a high availability Cloud SQL instance.
 *
 * @param {string} projectId - The ID of the Google Cloud project that contains the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID. This does not include the project ID.
 */
async function failover(projectId, instanceId) {
  try {
    // Retrieve the target instance settings to obtain the current settings version
    const [instance] = await client.get({
      project: projectId,
      instance: instanceId,
    });

    const rawSettingsVersion = instance.settings.settingsVersion;
    const settingsVersion =
      rawSettingsVersion &&
      typeof rawSettingsVersion === 'object' &&
      'value' in rawSettingsVersion
        ? rawSettingsVersion.value
        : rawSettingsVersion;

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

    console.log(`Failover initiated. Operation name: ${operation.name}`);
  } catch (err) {
    console.error(
      `error: Failover failed for project ${projectId}, instance ${instanceId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { failover };
// [END sqladmin_v1beta4_sqlinstancesservice_failover]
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

// [START sqladmin_v1_sqlinstancesservice_acquire_ssrs_lease]
'use strict';

const {SqlInstancesServiceClient} = require('@google-cloud/sql');

const client = new SqlInstancesServiceClient({fallback: true});

/**
 * Acquires an SSRS lease for a Cloud SQL for SQL Server instance.
 *
 * @param {string} projectId - The Google Cloud project ID containing the Cloud SQL instance.
 * @param {string} instanceId - The Cloud SQL instance ID (must start with a letter and contain up to 98 lowercase letters, numbers, and hyphens).
 */
async function acquireSsrsLease(projectId, instanceId) {
  try {
    const body = {
      acquireSsrsLeaseContext: {
        setupLogin: 'ssrs_setup_user',
        serviceLogin: 'ssrs_service_user',
        reportDatabase: 'ReportServer',
        duration: {
          seconds: 3600,
        },
      },
    };

    const request = {
      project: projectId,
      instance: instanceId,
      body,
    };

    const [response] = await client.acquireSsrsLease(request);
    console.log(`SSRS lease operation ID: ${response.operationId}`);
  } catch (err) {
    if (err.code) {
      console.error(
        `error: Google API error [${err.code}] acquiring SSRS lease for project=${projectId} instance=${instanceId}: ${err.message}`
      );
    } else {
      console.error(
        `error: Unexpected error acquiring SSRS lease for project=${projectId} instance=${instanceId}: ${err.message || err}`
      );
    }
    throw err;
  }
}

module.exports = { acquireSsrsLease };
// [END sqladmin_v1_sqlinstancesservice_acquire_ssrs_lease]
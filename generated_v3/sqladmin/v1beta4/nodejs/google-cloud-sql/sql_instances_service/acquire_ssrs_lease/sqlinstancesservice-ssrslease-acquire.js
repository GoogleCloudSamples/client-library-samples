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

// [START sqladmin_v1beta4_sqlinstancesservice_acquire_ssrs_lease]
'use strict';

const {v1beta4} = require('@google-cloud/sql');

const client = new v1beta4.SqlInstancesServiceClient({fallback: true});

/**
 * Acquires a lease for SQL Server Reporting Services (SSRS) setup on a Cloud SQL instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The Cloud SQL instance ID. Must be 98 characters or less, start with a letter, and contain lowercase letters, numbers, and hyphens.
 */
async function acquireSsrsLease(projectId, instanceId) {
  try {
    const body = {
      acquireSsrsLeaseContext: {
        setupLogin: 'ssrs_setup',
        serviceLogin: 'ssrs_service',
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
    console.log('Acquired SSRS lease successfully:', response);
  } catch (err) {
    console.error(
      `error: failed to acquire SSRS lease for project=${projectId} instance=${instanceId}: ${err.message || err}`
    );
    throw err;
  }
}

module.exports = { acquireSsrsLease };
// [END sqladmin_v1beta4_sqlinstancesservice_acquire_ssrs_lease]
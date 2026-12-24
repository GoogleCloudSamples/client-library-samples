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

// [START managedidentities_v1beta1_managedidentitiesservice_microsoftaddomain_create]
'use strict';

const {ManagedIdentitiesServiceClient} = require('@google-cloud/managed-identities');
const {status} = require('@grpc/grpc-js');

const client = new ManagedIdentitiesServiceClient();

/**
 * Creates a Microsoft Active Directory domain in Managed Service for Microsoft Active Directory.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} domainName - The caller-chosen domain name for the Microsoft Active Directory domain (for example, 'corp.example.com').
 */
async function createMicrosoftAdDomain(projectId, domainName) {
  try {
    const parent = `projects/${projectId}/locations/global`;
    const domain = {
      reservedIpRange: '10.0.0.0/24',
      locations: ['us-central1'],
    };

    const request = {
      parent,
      domainName,
      domain,
    };

    // Initiates the long-running domain creation operation
    const [operation] = await client.createMicrosoftAdDomain(request);
    console.log(`Operation started: ${operation.name}`);
    return operation;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Domain ${domainName} already exists:`, err.message);
    } else if (err.code === status.RESOURCE_EXHAUSTED) {
      console.error('Resource exhausted or quota limit reached:', err.message);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error('Permission denied when creating domain:', err.message);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error('Invalid arguments supplied for domain creation:', err.message);
    } else {
      console.error('Failed to create Microsoft Active Directory domain:', err.message || err);
    }
    throw err;
  }
}

module.exports = {createMicrosoftAdDomain};
// [END managedidentities_v1beta1_managedidentitiesservice_microsoftaddomain_create]
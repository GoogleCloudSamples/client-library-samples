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

'use strict';

// [START domains_v1beta1_domains_retrieve_register_parameters]

const {DomainsClient} = require('@google-cloud/domains');
const {status} = require('@grpc/grpc-js');

const client = new DomainsClient();

/**
 * Use the retrieveRegisterParameters method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (use 'global' for Cloud Domains).
 * @param {string} domainName - The domain name to check availability and registration parameters for. Unicode domain names must be expressed in Punycode format.
 */
async function retrieveRegisterParameters(projectId, locationId, domainName) {
  try {
    const location = `projects/${projectId}/locations/${locationId}`;
    const request = {
      location,
      domainName,
    };

    const [response] = await client.retrieveRegisterParameters(request);
    const registerParameters = response.registerParameters;

    console.log(`Domain name: ${registerParameters.domainName}`);
    console.log(`Availability: ${registerParameters.availability}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check the domain name format and ensure the location is valid: ${err.message}`
      );
    } else {
      console.error(
        `Error: RetrieveRegisterParameters failed for domain ${domainName} in location ${locationId} and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END domains_v1beta1_domains_retrieve_register_parameters]

module.exports = { retrieveRegisterParameters };
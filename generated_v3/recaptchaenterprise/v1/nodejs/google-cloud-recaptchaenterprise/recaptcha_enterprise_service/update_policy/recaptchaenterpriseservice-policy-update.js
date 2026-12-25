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

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_policy_update]
'use strict';

const {RecaptchaEnterpriseServiceClient} = require('@google-cloud/recaptcha-enterprise');

const client = new RecaptchaEnterpriseServiceClient();

/**
 * Updates the policy for a reCAPTCHA Enterprise key.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} keyId - The reCAPTCHA Enterprise key ID.
 */
async function updatePolicy(projectId, keyId) {
  const policy = {
    name: `projects/${projectId}/keys/${keyId}/policy`,
    clientSettings: {
      allowAllDomains: true,
    },
  };
  const updateMask = {
    paths: ['client_settings'],
  };

  try {
    const [response] = await client.updatePolicy({
      policy,
      updateMask,
    });

    console.log(`Policy updated: ${response.name}`);
    console.log(`Allow all domains: ${response.clientSettings?.allowAllDomains}`);
  } catch (err) {
    console.error(
      `error: failed to update policy for projectId=${projectId} keyId=${keyId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { updatePolicy };
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_policy_update]
# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START appengine_v1_applications_application_get]
import sys

import google.api_core.exceptions
from google.cloud import appengine_admin_v1

client = appengine_admin_v1.ApplicationsClient()


def get_application(app_id: str) -> None:
    """Retrieves an App Engine application by its resource name.

    Args:
        app_id: The ID of the App Engine application, which matches the Google Cloud project ID.
    """
    name = f"apps/{app_id}"

    request = appengine_admin_v1.GetApplicationRequest(name=name)

    try:
        response = client.get_application(request=request)
        print(f"Application ID: {response.id}")
        print(f"Location ID: {response.location_id}")
        print(f"Serving status: {response.serving_status.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetApplication request failed for application {app_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_applications_application_get]
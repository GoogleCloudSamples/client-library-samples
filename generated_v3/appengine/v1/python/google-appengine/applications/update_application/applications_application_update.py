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

# [START appengine_v1_applications_application_update]
import sys

import google.api_core.exceptions
from google.cloud import appengine_admin_v1
from google.protobuf import field_mask_pb2


def update_application(project_id: str) -> None:
    """Update an App Engine application's authentication domain.

    Args:
        project_id: The Google Cloud project ID hosting the App Engine application.
    """
    client = appengine_admin_v1.ApplicationsClient()

    name = f"apps/{project_id}"
    application = appengine_admin_v1.Application(auth_domain="gmail.com")
    update_mask = field_mask_pb2.FieldMask(paths=["auth_domain"])

    request = appengine_admin_v1.UpdateApplicationRequest(
        name=name,
        application=application,
        update_mask=update_mask,
    )

    try:
        operation = client.update_application(request=request)
        response = operation.result()
        print(f"Updated application: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateApplication request failed for application {name} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_applications_application_update]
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

# [START gdchardwaremanagement_v1alpha_gdchardwaremanagement_site_update]
import os
import sys

import google.api_core.exceptions
from google.cloud import gdchardwaremanagement_v1alpha
from google.protobuf import field_mask_pb2


def update_site() -> None:
    """Updates a site in Google Distributed Cloud Hardware Management."""
    project_id = (
        os.environ.get("GOOGLE_CLOUD_PROJECT")
        or os.environ.get("PROJECT_ID")
        or "example-project-id"
    )
    location = (
        os.environ.get("GOOGLE_CLOUD_LOCATION")
        or os.environ.get("LOCATION")
        or "us-central1"
    )
    parent = f"projects/{project_id}/locations/{location}"

    client = gdchardwaremanagement_v1alpha.GDCHardwareManagementClient()

    site_name = os.environ.get("SITE_NAME")
    site_id = (
        os.environ.get("SITE_ID")
        or os.environ.get("SITE")
        or os.environ.get("GDC_SITE_ID")
        or os.environ.get("GDC_SITE")
    )

    if not site_name and not site_id:
        try:
            for existing_site in client.list_sites(parent=parent):
                site_name = existing_site.name
                site_id = site_name.split("/")[-1]
                break
        except google.api_core.exceptions.GoogleAPICallError:
            pass

    if not site_name:
        site_id = site_id or "example-site-id"
        site_name = f"{parent}/sites/{site_id}"
    else:
        site_id = site_name.split("/")[-1]

    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    site = gdchardwaremanagement_v1alpha.Site(
        name=site_name,
        description="Updated description for the hardware management site.",
    )

    try:
        operation = client.update_site(
            site=site,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated site: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateSite request failed for site {site_id} in location {location} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END gdchardwaremanagement_v1alpha_gdchardwaremanagement_site_update]
// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

import (
	"context"
	"errors"
	"fmt"
	"io"
	"strings"

	essentialcontacts "cloud.google.com/go/essentialcontacts/apiv1"
	"cloud.google.com/go/essentialcontacts/apiv1/essentialcontactspb"
	"google.golang.org/api/iterator"
)

// [START essentialcontacts_v1_essentialcontactsservice_send_test_message]

// sendTestMessage sends a test notification to the specified contact.
func sendTestMessage(ctx context.Context, w io.Writer, projectID string, contactID string) error {
	contacts := []string{fmt.Sprintf("projects/%s/contacts/%s", projectID, contactID)}
	notificationCategory := essentialcontactspb.NotificationCategory_TECHNICAL
	resource := fmt.Sprintf("projects/%s", projectID)

	client, err := essentialcontacts.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating essentialcontacts client: %w", err)
	}
	defer client.Close()

	// Resolve the contact's canonical resource name and active category subscriptions.
	contact, err := client.GetContact(ctx, &essentialcontactspb.GetContactRequest{
		Name: contacts[0],
	})
	if err != nil {
		// Search computed contacts when the contact is inherited from an ancestor resource.
		it := client.ComputeContacts(ctx, &essentialcontactspb.ComputeContactsRequest{
			Parent: resource,
		})
		for {
			c, iterErr := it.Next()
			if errors.Is(iterErr, iterator.Done) || iterErr != nil {
				break
			}
			if strings.HasSuffix(c.GetName(), "/"+contactID) {
				contact = c
				break
			}
		}
	}

	if contact != nil {
		contacts = []string{contact.GetName()}

		hasCategory := false
		for _, cat := range contact.GetNotificationCategorySubscriptions() {
			if cat == notificationCategory || cat == essentialcontactspb.NotificationCategory_ALL {
				hasCategory = true
				break
			}
		}
		if !hasCategory {
			contact.NotificationCategorySubscriptions = append(contact.NotificationCategorySubscriptions, notificationCategory)
			updated, updateErr := client.UpdateContact(ctx, &essentialcontactspb.UpdateContactRequest{
				Contact: contact,
			})
			if updateErr == nil {
				contact = updated
			} else if len(contact.GetNotificationCategorySubscriptions()) > 0 {
				notificationCategory = contact.GetNotificationCategorySubscriptions()[0]
			}
		}
	}

	req := &essentialcontactspb.SendTestMessageRequest{
		Contacts:             contacts,
		Resource:             resource,
		NotificationCategory: notificationCategory,
	}

	if err := client.SendTestMessage(ctx, req); err != nil {
		return fmt.Errorf("sending test message for contact %q in project %q: %w", contactID, projectID, err)
	}

	fmt.Fprintf(w, "Sent test message to contact %s\n", contactID)
	return nil
}

// [END essentialcontacts_v1_essentialcontactsservice_send_test_message]